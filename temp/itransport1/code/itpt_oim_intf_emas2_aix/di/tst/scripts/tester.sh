##!/bin/ksh
######################################################################
# STERIA * Project TRAFFIC EXPERT
######################################################################
# MODULE  : TESTER_DI
# FICHIER : TESTER.SH
######################################################################
# DESCRIPTION :
# 
# This script automates testing on application testers with 
# pre-designed inputs. 
#
# SYNTAX:
#	tester.sh <exe> <inputdata>
#
######################################################################
# HISTORIQUE                                   
# VERSION DATE     AUTEUR MODIF   DESCRIPTION
# 1.0     09-01-03 TOH            Creation 
######################################################################

Usage()
{
	echo "usage : tester.sh <exe> <datafile>"
	echo "  with <exe>      : tester executable"
	echo "       <datafile> : input data file"
	echo "  eg. tester.sh ../exe/tester_di_els.x testels.dat"
	echo
}

error=false

if [ $# != 2 ]
then
    echo "WARNING*** Wrong parameter number"
    Usage
    exit 0
fi

if [ $1 = "-help" ]
then
    Usage
    exit 1
fi

if [ -f `which perl` ]	# Check if perl exists & in the path
then
    if [ ! -f $1 ]
    then
	echo "WARNING*** $1 not found."
	exit 0
    fi

    if [ ! -f $2 ]
    then
	echo "WARNING*** $2 not found."
	exit 0
    fi

    # Remove all # comments
    perl -wlne'/### END ###/&&exit;/^#/&&next;s/\s+#.*//;print "$_"' $2 > input

    # Execute tester with test data 
    $1 < input

    # Remove the test data
    #rm input
else
    echo "WARNING*** This script needs perl to execute"
    exit 0
fi
