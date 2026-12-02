#!/usr/bin/env bash

sort input.txt | uniq -c | sort | tail -n 3
echo
sort input.txt | uniq -c | sort | head -n 3
