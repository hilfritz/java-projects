xjc -target 2.1 -d ..\src -p itransport.tim.diss.neawebservice.xml.entity.nowcast_2hr 2hr_nowcast.xsd
xjc -target 2.1 -d ..\src -p itransport.tim.diss.neawebservice.xml.entity.nowcast_4days 4days_nowcast.xsd
xjc -target 2.1 -d ..\src -p itransport.tim.diss.neawebservice.xml.entity.nowcast_24hr 24hr_nowcast.xsd
xjc -target 2.1 -d ..\src -p itransport.tim.diss.neawebservice.xml.entity.earthquake earthquake.xsd
xjc -target 2.1 -d ..\src -p itransport.tim.diss.neawebservice.xml.entity.heavy_rain_warning heavy_rain_warning.xsd
xjc -target 2.1 -d ..\src -p itransport.tim.diss.neawebservice.xml.entity.pm25_update pm2.5_update.xsd -b pm2.5_update.xjb
xjc -target 2.1 -d ..\src -p itransport.tim.diss.neawebservice.xml.entity.psi_update psi_update.xsd -b psi_update.xjb
xjc -target 2.1 -d ..\src -p itransport.tim.diss.neawebservice.xml.entity.uvi uvi.xsd