# Advent of Code Submissions

Right now it is spready between a number of repos. This will be consolidated to this one.
- [2025 & 2026](https://github.com/nikgil/Advent-Of-Code) (this one)
- [2021](https://github.com/nikgil/AdventOfCode2021)
- [2020](https://github.com/nikgil/AdventOfCode2020)
- [2019](https://github.com/nikgil/Advent-of-Code-2019)
- [2018](https://github.com/nikgil/advent-2018)

## Advent of Code Runs
All runs, comments, profiling can be found [here](https://nikgil.github.io/Advent-Of-Code/).

## AI Disclosure
You will see an [AGENTS.md](./AGENTS.md) file located here. I use AI for the following use cases:
- Updating pom.xml
- Filling in some copy-paste stuff in [aoc.sh](./aoc.sh)
- Acting as an assistant/tutor with Advent of Code questions. I use it to bounce ideas, not come up with implementations or code.
- Help with Java syntax/APIs.
- Setting up the github-pages. I find this part a little tedious so hand off that entirely.

So basically, my goal is to code this myself as much as I can and think through the puzzles. I only use it when I'm stuck in actual questions.

## aoc.sh
This is a utility shell script so both myself and the AI assistant can utilise to create boilerplate code, retrieve AOC prompts and inputs (caching using text file):
- `new_year`: creates a new folder for the specified year.
- `new_day`: creates new files for the target day (test, input, solution). Pulls the day input into a txt file if one does not already exist.
- `get_puzzle`: gets the puzzle prompt/body. -f flag forces a load even if the text file already exists. Mainly done when I complete part 1 and need to load part 2. 
- `submit` & `submit_answer`: submits the answer for specified part of question. The response is a little hand-wavy using string parsing.
- `profile`: profile my solutions for memory and run time.
