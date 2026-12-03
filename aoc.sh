BASE_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)";
AOC_PATH="java/dev/sirnik/aoc"

if [[ -f "${BASE_DIR}/.env" ]]; then
    source "${BASE_DIR}/.env";
fi

new_year() {
    local target_year="${1:-$CURRENT_YEAR}";
    
    if [[ -z "${target_year}" ]]; then
        target_year=$(date +%Y);
        echo "year argument or CURRENT_YEAR env variable not supplied so setting current year: ${target_year}" >&2;
    elif [[ ! "${target_year}" =~ ^[0-9]+$ ]]; then
        echo "The argument needs to be year" >&2;
        exit 1; 
    fi

    local year_folder="y${target_year}";
    local main_dir="${BASE_DIR}/src/main/${AOC_PATH}/${year_folder}";
    local resources_dir="${BASE_DIR}/src/main/resources/${year_folder}";
    local test_dir="${BASE_DIR}/src/test/${AOC_PATH}/${year_folder}";

    if [[ ! -d $main_dir ]]; then
        mkdir $main_dir;
        echo "Created main dir ${main_dir}" >&2;
    fi

    if [[ ! -d $resources_dir ]]; then
        mkdir $resources_dir;
        echo "Created resources dir ${resources_dir}" >&2;
    fi

    if [[ ! -d $test_dir ]]; then
        mkdir $test_dir;
        echo "Created test dir ${test_dir}" >&2;
    fi

    echo "${target_year}"
}

retrieve_input() {
    local year="$1";
    local day="$2";
    local target_file="$3";

    if [[ -z "$API_KEY" ]]; then
        echo "You need to supply your AOC key to retrieve input" >&2;
        exit 1;
    fi

    local url="https://adventofcode.com/${year}/day/${day}/input";

    if ! curl --fail --silent --show-error \
            --cookie "session=$API_KEY" \
            -o "${target_file}" \
            "${url}"; then
        rm -f "${target_file}";
        echo "Failed to download input from ${url}" >&2;
        exit 1;
    fi

    echo "Downloaded input from ${url}";
}

new_day() {
    if [[ "$#" -ne 0 && "$#" -ne 2 ]]; then
        echo "usage: aoc.sh new_day [year day]" >&2;
        exit 1;
    fi

    if [[ "$#" -eq 2 && ! "$1" =~ ^20[0-9]{2}$ ]]; then
        echo "year must be a four digit year, got: $1" >&2;
        exit 1;
    fi

    local year;
    if ! year=$(new_year "$@"); then
        exit 1;
    fi

    if [[ "$#" -gt 1 ]]; then
        shift
    fi

    local day="${1:-$(date +%-d)}";

    if [[ ! "$day" =~ ^([1-9]|1[0-9]|2[0-5])$ ]]; then
        echo "day must be a number from 1 to 25, got: $day" >&2;
        exit 1;
    fi

    local year_folder="y${year}";
    local main_file="${BASE_DIR}/src/main/${AOC_PATH}/${year_folder}/Day${day}.java";
    local resources_file="${BASE_DIR}/src/main/resources/${year_folder}/Day${day}.txt";
    local test_file="${BASE_DIR}/src/test/${AOC_PATH}/${year_folder}/Day${day}Test.java";

    if [[ ! -f $main_file ]]; then
    #sed "s/{name1}/$name1/g; s/{name2}/$name2/g" input.txt
        sed "s/{year}/$year/g; s/{day}/$day/g"  "${BASE_DIR}/templates/Day.java.template" > $main_file;
        echo "Created main file ${main_file}" >&2;
    fi

    if [[ ! -f $resources_file ]]; then
        touch $resources_file;
        echo "Created resources file ${resources_file}";
    fi

    if [[ ! -s "$resources_file" ]]; then
        retrieve_input $year $day $resources_file
    fi

    if [[ ! -f $test_file ]]; then
        sed "s/{year}/$year/g; s/{day}/$day/g"  "${BASE_DIR}/templates/DayTest.java.template" > $test_file;
        echo "Created test file ${test_file}";
    fi
}

submit_answer() {
    local level="${1}"
    local answer="${2}"
    local year="${3:-${CURRENT_YEAR:-$(date +%-Y)}}";
    local day="${4:-$(date +%-d)}";

    if [[ "$#" -lt 2 || "$#" -gt 4 ]]; then
        echo "usage: aoc.sh submit_answer level answer [year] [day]" >&2;
        exit 1;
    fi

    if [[ ! "$level" =~ ^[12]$ ]]; then
        echo "level must be 1 or 2, got: $level" >&2;
        exit 1;
    fi

    if [[ -z "$answer" ]]; then
        echo "answer must not be empty" >&2;
        exit 1;
    fi

    if [[ ! "$year" =~ ^20[0-9]{2}$ ]]; then
        echo "year must be a four digit year, got: $year" >&2;
        exit 1;
    fi

    if [[ ! "$day" =~ ^([1-9]|1[0-9]|2[0-5])$ ]]; then
        echo "day must be a number from 1 to 25, got: $day" >&2;
        exit 1;
    fi
    
    if [[ -z "$API_KEY" ]]; then
        echo "You need to supply your AOC key to retrieve input" >&2;
        exit 1;
    fi

    local resp;
    if ! resp=$(curl --fail --silent --show-error \
            --cookie "session=$API_KEY" \
            --data "level=$level" \
            --data-urlencode "answer=$answer" \
            "https://adventofcode.com/$year/day/$day/answer"); then
        echo "Request to submit the answer failed" >&2;
        exit 1;
    fi
    
    local msg=$(tr '\n' ' ' <<<"$resp" | sed -n 's:.*<article>\(.*\)</article>.*:\1:p' | sed 's/<[^>]*>//g')

    case "$msg" in
        *"answer too recently"*)        echo "RATE LIMITED: $msg"; exit 2 ;;
        *"not the right answer"*)       echo "WRONG: $msg";        exit 0 ;;
        *"right level"*)                echo "WRONG LEVEL (already solved?)"; exit 1 ;;
        *"the right answer"*)           echo "CORRECT"; exit 0 ;;
        *)                              echo "Unknown response:"; echo "$msg"; exit 3 ;;
    esac
}

# parsing and executing
command="$1"
shift

case "$command" in
    new_year)       new_year "$@" ;;
    new_day)        new_day "$@" ;;
    submit)         submit_answer "$@" ;;
    submit_answer)  submit_answer "$@" ;;
    *)              echo "unknown command: $command" >&2
                    exit 1 ;;
esac