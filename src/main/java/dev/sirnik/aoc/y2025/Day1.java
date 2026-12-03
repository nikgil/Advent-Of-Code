package dev.sirnik.aoc.y2025;

import dev.sirnik.aoc.Day;

public class Day1 extends Day {

    public Day1() {
        super(1);
    }
    
    @Override
    public void solvePart1(String[] input) {
        int pos = 50;
        long zeroCount = 0L;

        for(String in : input) {
            int num = Integer.parseInt(in.substring(1)) % 100;
            if(in.charAt(0) == 'L') {
                num *= -1;
            }

            pos += num;

            if(pos < 0) {
                pos = 100 + pos;
            } else if(pos > 99) {
                pos = pos - 100;
            }

            if(pos == 0) {
                zeroCount++;
            }
        }

        System.out.println(zeroCount);
    }

    @Override
    public void solvePart2(String[] input) {
        int pos = 50;
        long zeroCount = 0L;

        for(String in : input) {
            int num = Integer.parseInt(in.substring(1));

            int rem = num % 100;
            int revs = num / 100;

            int prev = pos;

            if(in.charAt(0) == 'L') {
                rem *= -1;
            }

            pos += rem;

            if(pos < 0) {
                pos = 100 + pos;
                
                if(prev != 0) {
                    zeroCount++;
                }
            } else if(pos > 99) {
                pos = pos - 100;
                
                if(prev != 0) {
                    zeroCount++;
                }
            } else if(pos == 0) {
                zeroCount++;
            }

            zeroCount += revs;
        }

        System.out.println(zeroCount);
    }
    
}
