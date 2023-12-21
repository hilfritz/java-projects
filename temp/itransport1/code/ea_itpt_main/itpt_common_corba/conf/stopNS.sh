#!/bin/sh

VBROKER_ADM=/usr/local/BES/var/vbroker/adm
export VBROKER_ADM

BES_LIC_DIR=/usr/local/BES/var
export BES_LIC_DIR

BES_LIC_DEFAULT_DIR=/usr/local/BES/license
export BES_LIC_DEFAULT_DIR

VBROKERDIR=/usr/local/BES
export VBROKERDIR

PATH=/usr/local/BES/bin:/usr/java6_64/bin:/usr/local/BES/bin/apache2:${PATH}
export PATH

LIBPATH=/usr/local/BES/lib:/usr/local/BES/lib/apache2:${LIBPATH}
export LIBPATH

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



$VBROKERDIR/bin/nsutil -VBJprop ORBInitRef=NameService=file://$VBROKERDIR/bin/ns.ior shutdown NameService

killProcess nameserv

echo "Naming service has been shutdown successfully"
