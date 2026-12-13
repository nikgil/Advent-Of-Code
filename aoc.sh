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

get_input() {
    local usage="usage: aoc.sh get_input [-f] [year day]";
    local force=0;
    local args=();
    local arg;

    for arg in "$@"; do
        case "$arg" in
            -f) force=1 ;;
            -*) echo "$usage" >&2; exit 1 ;;
            *)  args+=("$arg") ;;
        esac
    done

    if [[ "${#args[@]}" -ne 0 && "${#args[@]}" -ne 2 ]]; then
        echo "$usage" >&2;
        exit 1;
    fi

    local year="${args[0]:-${CURRENT_YEAR:-$(date +%Y)}}";
    local day="${args[1]:-$(date +%-d)}";

    if [[ ! "$year" =~ ^20[0-9]{2}$ ]]; then
        echo "year must be a four digit year, got: $year" >&2;
        exit 1;
    fi

    if [[ ! "$day" =~ ^([1-9]|1[0-9]|2[0-5])$ ]]; then
        echo "day must be a number from 1 to 25, got: $day" >&2;
        exit 1;
    fi

    local resources_dir="${BASE_DIR}/src/main/resources/y${year}";
    local target_file="${resources_dir}/Day${day}.txt";

    if [[ -s "$target_file" && "$force" -eq 0 ]]; then
        echo "Input already saved in ${target_file} (use -f to download again)";
        return 0;
    fi

    mkdir -p "$resources_dir";

    # download to a temp file first so a failed forced download
    # doesn't destroy the input that is already there
    local tmp_file="${target_file}.tmp";
    retrieve_input "$year" "$day" "$tmp_file";
    mv "$tmp_file" "$target_file";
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
        sed "s/{year}/$year/g; s/{day}/$day/g"  "${BASE_DIR}/templates/Day.java.template" > $main_file;
        echo "Created main file ${main_file}" >&2;
    fi

    if [[ ! -f $resources_file ]]; then
        touch $resources_file;
        echo "Created resources file ${resources_file}";
    fi

    if [[ ! -s "$resources_file" ]]; then
        get_input "$year" "$day"
    fi

    if [[ ! -f $test_file ]]; then
        sed "s/{year}/$year/g; s/{day}/$day/g"  "${BASE_DIR}/templates/DayTest.java.template" > $test_file;
        echo "Created test file ${test_file}";
    fi
}

get_puzzle() {
    local usage="usage: aoc.sh get_puzzle [-f] [year day]";
    local force=0;
    local args=();
    local arg;

    for arg in "$@"; do
        case "$arg" in
            -f) force=1 ;;
            -*) echo "$usage" >&2; exit 1 ;;
            *)  args+=("$arg") ;;
        esac
    done

    if [[ "${#args[@]}" -ne 0 && "${#args[@]}" -ne 2 ]]; then
        echo "$usage" >&2;
        exit 1;
    fi

    local year="${args[0]:-${CURRENT_YEAR:-$(date +%Y)}}";
    local day="${args[1]:-$(date +%-d)}";

    if [[ ! "$year" =~ ^20[0-9]{2}$ ]]; then
        echo "year must be a four digit year, got: $year" >&2;
        exit 1;
    fi

    if [[ ! "$day" =~ ^([1-9]|1[0-9]|2[0-5])$ ]]; then
        echo "day must be a number from 1 to 25, got: $day" >&2;
        exit 1;
    fi

    local resources_dir="${BASE_DIR}/src/main/resources/y${year}";
    local target_file="${resources_dir}/Day${day}PuzzlePrompt.txt";

    if [[ -s "$target_file" && "$force" -eq 0 ]]; then
        echo "Puzzle already saved in ${target_file} (use -f to download again)";
        return 0;
    fi

    if [[ -z "$API_KEY" ]]; then
        echo "You need to supply your AOC key to retrieve the puzzle" >&2;
        exit 1;
    fi

    local url="https://adventofcode.com/${year}/day/${day}";
    local page;

    if ! page=$(curl --fail --silent --show-error \
            --cookie "session=$API_KEY" \
            "${url}"); then
        echo "Failed to download puzzle from ${url}" >&2;
        exit 1;
    fi

    # keep only the <article> blocks (one per unlocked part) and turn them into plain text
    local text;
    text=$(awk '
        /<article/ { in_article = 1 }
        in_article {
            line = $0
            gsub(/<\/h2>/, "\n\n", line)
            gsub(/<li>/, "- ", line)
            gsub(/<[^>]*>/, "", line)
            gsub(/&lt;/, "<", line)
            gsub(/&gt;/, ">", line)
            gsub(/&quot;/, "\"", line)
            gsub(/&apos;/, "\047", line)
            gsub(/&amp;/, "\\&", line)
            print line
        }
        /<\/article>/ { in_article = 0; print "" }
    ' <<<"$page");

    # leave any existing file untouched if the page had nothing usable
    if [[ -z "$text" ]]; then
        echo "No puzzle text found at ${url}" >&2;
        exit 1;
    fi

    mkdir -p "$resources_dir";
    printf '%s\n' "$text" > "$target_file";

    echo "Saved puzzle from ${url} to ${target_file}";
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

# prints the days of a year that have both a solution and an input, e.g. 1,2,10
solved_days() {
    local year="$1";
    local file day;

    for file in "${BASE_DIR}/src/main/${AOC_PATH}/y${year}"/Day*.java; do
        day="${file##*/Day}";
        day="${day%.java}";

        if [[ ! "$day" =~ ^[0-9]+$ ]]; then
            continue;
        fi

        if [[ ! -s "${BASE_DIR}/src/main/resources/y${year}/Day${day}.txt" ]]; then
            echo "Skipping ${year} day ${day}: no input" >&2;
            continue;
        fi

        echo "$day";
    done | sort -n | paste -sd, -
}

profile() {
    local usage="usage: aoc.sh profile [year [day [part]]] [-- jmh options]";
    local args=();

    # everything before -- is ours, everything after it goes to JMH
    while [[ "$#" -gt 0 && "$1" != "--" ]]; do
        args+=("$1");
        shift;
    done

    if [[ "$1" == "--" ]]; then
        shift;
    fi

    if [[ "${#args[@]}" -gt 3 ]]; then
        echo "$usage" >&2;
        exit 1;
    fi

    local year="${args[0]}";
    local day="${args[1]}";
    local part="${args[2]}";

    if [[ "${#args[@]}" -ge 1 && ! "$year" =~ ^20[0-9]{2}$ ]]; then
        echo "year must be a four digit year, got: $year" >&2;
        exit 1;
    fi

    if [[ "${#args[@]}" -ge 2 && ! "$day" =~ ^([1-9]|1[0-9]|2[0-5])$ ]]; then
        echo "day must be a number from 1 to 25, got: $day" >&2;
        exit 1;
    fi

    if [[ "${#args[@]}" -eq 3 && ! "$part" =~ ^[12]$ ]]; then
        echo "part must be 1 or 2, got: $part" >&2;
        exit 1;
    fi

    local years=();
    local dir;

    if [[ -n "$year" ]]; then
        years=("$year");
    else
        for dir in "${BASE_DIR}/src/main/${AOC_PATH}"/y20[0-9][0-9]; do
            years+=("${dir##*/y}");
        done
    fi

    # one "year:days" entry per JMH run, so we never ask for a day that doesn't exist
    local runs=();
    local y days;

    for y in "${years[@]}"; do
        if [[ -n "$day" ]]; then
            if [[ ! -f "${BASE_DIR}/src/main/${AOC_PATH}/y${y}/Day${day}.java" ]]; then
                echo "No solution for ${y} day ${day}" >&2;
                exit 1;
            fi

            if [[ ! -s "${BASE_DIR}/src/main/resources/y${y}/Day${day}.txt" ]]; then
                echo "No input for ${y} day ${day}" >&2;
                exit 1;
            fi

            days="$day";
        else
            days=$(solved_days "$y");
        fi

        if [[ -n "$days" ]]; then
            runs+=("${y}:${days}");
        fi
    done

    if [[ "${#runs[@]}" -eq 0 ]]; then
        echo "Nothing to profile" >&2;
        exit 1;
    fi

    local classpath_file="${BASE_DIR}/target/classpath.txt";

    if ! mvn -q -f "${BASE_DIR}/pom.xml" clean compile dependency:build-classpath \
            -Dmdep.includeScope=runtime \
            -Dmdep.outputFile="${classpath_file}"; then
        echo "Build failed" >&2;
        exit 1;
    fi

    local classpath="${BASE_DIR}/target/classes:$(cat "${classpath_file}")";
    local filter="DayBenchmark\.runPart${part:-[12]}\$";
    local run;

    for run in "${runs[@]}"; do
        if ! java -cp "${classpath}" org.openjdk.jmh.Main "${filter}" \
                -p "year=${run%%:*}" \
                -p "day=${run#*:}" \
                -foe true \
                -prof gc \
                "$@"; then
            echo "Benchmark failed" >&2;
            exit 1;
        fi
    done
}

# parsing and executing
command="$1"
shift

case "$command" in
    new_year)       new_year "$@" ;;
    new_day)        new_day "$@" ;;
    get_input)      get_input "$@" ;;
    get_puzzle)     get_puzzle "$@" ;;
    submit)         submit_answer "$@" ;;
    submit_answer)  submit_answer "$@" ;;
    profile)        profile "$@" ;;
    *)             echo "unknown command: $command" >&2
                    exit 1 ;;
esac