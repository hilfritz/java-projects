#!/bin/sh

VBROKER_ADM=/usr/local/BES/var/vbroker/adm
export VBROKER_ADM

BES_LIC_DIR=/usr/local/BES/var
export BES_LIC_DIR

BES_LIC_DEFAULT_DIR=/usr/local/BES/license
export BES_LIC_DEFAULT_DIR

OSAGENT_PORT=14000
export OSAGENT_PORT

VBROKERDIR=/usr/local/BES
export VBROKERDIR

PATH=/usr/local/BES/bin:/usr/java6_64/bin:/usr/local/BES/bin/apache2:${PATH}
export PATH

LIBPATH=/usr/local/BES/lib:/usr/local/BES/lib/apache2:${LIBPATH}
export LIBPATH

java -version

$VBROKERDIR/bin/osagent &

echo "OSAgent is started"

$VBROKERDIR/bin/nameserv -config $VBROKERDIR/bin/naming.properties -J-Dlog4j.configuration=file://$VBROKERDIR/bin/naming.properties -J-Xms128m -J-Xmx128m &

echo "Naming server is started"
