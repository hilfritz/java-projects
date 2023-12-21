#!/bin/bash
#
# File:   build.sh
# Author: Zhang Ying
#
# Created on Nov 19, 2013, 7:14:33 PM
#
export ORACLE_HOME=/usr/local/oracle_9i
echo "Building lxedi.a ..."
cd ../di/xe_src/
make -f makefile clean
make -f makefile all
echo "Building emas2 ..."
cd ../../EMASInterface2_aix
make -f makefile clean
make -f makefile
echo "EMAS Interface 2 was built successfully!"
