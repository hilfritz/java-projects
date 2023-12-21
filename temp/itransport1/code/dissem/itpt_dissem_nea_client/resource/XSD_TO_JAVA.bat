xjc -target 2.1 -d ..\src -p itransport.oim.intf.nea.xmlEntity.nowcast_2hr 2hr_nowcast.xsd
xjc -target 2.1 -d ..\src -p itransport.oim.intf.nea.xmlEntity.nowcast_4days 4days_nowcast.xsd
xjc -target 2.1 -d ..\src -p itransport.oim.intf.nea.xmlEntity.nowcast_24hr 24hr_nowcast.xsd
::xjc -target 2.1 -d ..\src\main\java -p itransport.oim.intf.nea.xmlEntity.earthquake earthquake.xsd
::xjc -target 2.1 -d ..\src\main\java -p itransport.oim.intf.nea.xmlEntity.heavy_rain_warning heavy_rain_warning.xsd
::xjc -target 2.1 -d ..\src\main\java -p itransport.oim.intf.nea.xmlEntity.pm25_update pm2.5_update.xsd -b pm2.5_update.xjb
::xjc -target 2.1 -d ..\src\main\java -p itransport.oim.intf.nea.xmlEntity.psi_update psi_update.xsd -b psi_update.xjb
::xjc -target 2.1 -d ..\src\main\java -p itransport.oim.intf.nea.xmlEntity.uvi uvi.xsd
pause