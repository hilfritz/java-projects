#interface name must be the first parameter
export EMAS2LOG=emasinterface2.log
#while true
#do
./emas2 -ORBInitRef NameService=iioploc://10.180.8.48:20002/NameService  -Dvbroker.agent.enableLocator=false ITRANSPORT EMAS oi_emas2
#done

