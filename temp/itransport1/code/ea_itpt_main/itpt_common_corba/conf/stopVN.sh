#!/bin/sh

killProcess() {
	process=`/usr/bin/ps -edf | grep $1 | grep -v grep`
	pr_id=`echo $process | cut -f2 -d' '`
	if [ "$pr_id" != "" ]; then
		echo "killing process $1 ($pr_id)"
		kill $pr_id
		sleep 30
	fi

	process=`/usr/bin/ps -edf | grep $1 | grep -v grep`
	pr_id=`echo $process | cut -f2 -d' '`
	if [ -n "$pr_id" ]; then
		echo "Force kill for process $1 ($pr_id)"
		kill -9 $pr_id
	fi
}
killProcess visinotify

echo "VisiNotify has been shutdown successfully!"

