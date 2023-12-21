#!/bin/ksh
#stty istrip

cur_date=`date +"%Y/%m/%d %H:%M:%S"`
checkProcess() {
	process=`/usr/bin/ps -edf | grep $1 | grep -v grep`
	pr_id=`echo $process | cut -f2 -d' '`
	if [ "$pr_id" != "" ]; then
		thread_cnt=`ps -o thcount -p $pr_id | tail -n 1 |tr -d ' '`
		echo "$cur_date - Process $1 : running $pr_id ($thread_cnt treads)"

	else
		echo "$cur_date - Process $1 : not running"
	fi
}

############################
#   CHECKING VB...

checkProcess nameserv
checkProcess visinotify
