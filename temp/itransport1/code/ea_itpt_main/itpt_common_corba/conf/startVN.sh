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

VISI_LOG_DIR=.
export VISI_LOG_DIR

VISI_PARAMS="\
	-Dvbroker.notify.channel.threadMaxIdle=5 \
	-Dvbroker.notify.channel.suspendOnCommFailure=true \
	-Dvbroker.notify.threadPool.threadMax=100 \
	-Dvbroker.notify.threadPool.threadMin=30 \
	-Dvbroker.notify.threadPool.threadMaxIdle=20 \
	-Dvbroker.log.enable=true \
	-Dvbroker.log.logLevel=warnning"

$VBROKERDIR/bin/visinotify $VISI_PARAMS  1> $VISI_LOG_DIR/visinotify.log 2>&1 &

echo "VisiNotify has been started successfully"
