/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* MODULE  : XEDI 
* File : XDCDI.H 
**********************************************************************
* DESCRIPTION :
*
* This file contains all the constants defined for XEDI modules.
* 
**********************************************************************
* HISTORY                                   
* VERSION DATE     AUTHOR MODIF   DESCRIPTION
* 1.0     13-09-02 TOH            Creation
* 1.0.1   07-02-03 TOH		  Added comments.
* 				  Added Unattended vehicle type code.
*********************************************************************/

#ifndef xdcdi
#define xdcdi

/* CONSTANTS DEFINITIONS ********************************************/
#define	OK		1	/* Successful return */
#define NOK		0	/* Failure return */

/* ELS TYPES */

/***********************************************************************
* +++MODIFIED: 2003-05-06, TOH+++                                      *
* Redefine event type code base on ICD 2.                              *
***********************************************************************/
#define XDCDI_ACCIDENT          0	/* accident */
#define XDCDI_CHANTIER          1	/* roadwork */
#define XDCDI_MANIF             2	/* Demonstration */
#define XDCDI_PANNE             3	/* Vehicle Breakdown */
#define XDCDI_METEO             4	/* Weather */
#define XDCDI_OBJET             5	/* Obstacle */
#define XDCDI_ANIMAL            6	/* Stray Animal */
#define XDCDI_COUPURE           7	/* Roadblock */
#define XDCDI_BOUCHON           8	/* Slow traffic */
#define XDCDI_DIVERS            9	/* Miscellaneous */
#define XDCDI_GENERIQUE         10	/* Undefined */
#define XDCDI_DIVERSION		11	/* Diversion */
#define XDCDI_DEVIATION		12	/* Deviation */
#define XDCDI_CONVOY		13	/* Convoy */
#define XDCDI_UNATTENDED	14	/* Unattended vehicle */

/*#define XDCDI_ACCIDENT          0 */	
/*#define XDCDI_CHANTIER          1	 */
/*#define XDCDI_UNATTENDED	2*/
/*#define XDCDI_PANNE             3*/	
/*#define XDCDI_OBJET             4*/
/*#define XDCDI_BOUCHON           5*/
/*#define XDCDI_COUPURE           6*/	
/*#define XDCDI_DIVERSION		7	*/
/*#define XDCDI_DIVERS            8*/	
/*#define XDCDI_METEO             9*/

/*#define XDCDI_MANIF             14 */
/*#define XDCDI_ANIMAL            11	*/
/*#define XDCDI_GENERIQUE         10	*/
/*#define XDCDI_DEVIATION		12	*/
/*#define XDCDI_CONVOY		13	*/

#endif /* xdcdi */

