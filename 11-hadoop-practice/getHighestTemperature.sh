#!/usr/bin/env bash
for data in ncdc/*
do
	gunzip -c $data | \
		awk '{ temp = substr($0, 88, 5)+0;
			q = substr($0, 93, 1);
			date = substr($0,16, 8);
			if( temp != 9999 && q~/[01459]/ && temp > max) max = temp}
			END { print date; print max;}'
done
