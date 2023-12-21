--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body TRAFFIC_DATA
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."TRAFFIC_DATA" as

procedure syncdata as
begin
traffic_data.drop_table;
traffic_data.delete_olddata;
traffic_data.insert_data;
end syncdata;

  /* TODO enter package declarations (types, exceptions, methods etc) here */
procedure delete_olddata as
vsql varchar(2000);
begin
for rec in (select * from getdata where active='Y' and remove='Y' order by tblname)
loop
case rec.action
when 'R' then
vsql:='delete dbo.'||rec.tblname|| ' where date_time <trunc(sysdate-'||rec.retention||')';
when 'T' then
vsql:='truncate table dbo.'||rec.tblname;
end case;
insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'START TO DELETE OLD DATA:'||vsql );
execute immediate vsql;
commit;
insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'END TO DELETE OLD DATA:'||vsql );
commit;
end loop;
end delete_olddata;

procedure drop_table as
begin

--query table: 
execute immediate 'drop table dbo.HIST_PP_CMD_LOG purge';
insert into getdata_log (tblname, start_time, vresult) values('HIST_PP_CMD_LOG',sysdate,'Drop table HIST_PP_CMD_LOG' );
execute immediate 'drop type HIST_PP_CMD_OBJ force';
insert into getdata_log (tblname, start_time, vresult) values('HIST_PP_CMD_OBJ',sysdate,'Drop table HIST_PP_CMD_OBJ' );
execute immediate 'drop type HIST_PP_CMD_TBL force';
insert into getdata_log (tblname, start_time, vresult) values('HIST_PP_CMD_TBL',sysdate,'Drop table HIST_PP_CMD_TBL' );
execute immediate 'drop table dbo.HIST_ACTIVATED_IP purge';
insert into getdata_log (tblname, start_time, vresult) values('HIST_ACTIVATED_IP',sysdate,'Drop table HIST_ACTIVATED_IP' );
execute immediate 'drop type ACTIVATED_IP_TBL force';
insert into getdata_log (tblname, start_time, vresult) values('ACTIVATED_IP_TBL',sysdate,'Drop table ACTIVATED_IP_TBL' );
execute immediate 'drop type ACTIVATED_IP_OBJ force';
insert into getdata_log (tblname, start_time, vresult) values('ACTIVATED_IP_OBJ',sysdate,'Drop table ACTIVATED_IP_OBJ' );
execute immediate 'drop table tm55_eway_stretch purge';
insert into getdata_log (tblname, start_time, vresult) values('TM55_EWAY_STRETCH',sysdate,'Drop table TM55_EWAY_STRETCH' );


--execute immediate 'drop type HIST_PP_CMD_TBL force';

end;
PROCEDURE insert_data as
max_date date;
vsql varchar(2000); 
verror varchar(2000);
vfunction varchar(200);

begin
for rec in (select * from getdata where active='Y' order by tblname) 
loop
vfunction:=rec.tblname || ' INSERT NEW DATA';

case rec.action
when 'A' then
      vsql:='update getdata set result=''IN PROCESS'' ,start_time=sysdate where tblname='''||rec.tblname||'''';
      execute immediate vsql;
      commit;
      insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'START TO INSERT NEW DATA:'||vsql );
      vsql:='insert into dbo.'||rec.tblname|| ' select * from '||rec.tblname||'@historical where '||rec.date_col||' between to_date('''||rec.maxdate||''',''DD_MM_YYYY HH24:MI:SS'')+1/86400 and trunc(sysdate)-1/86400';
      execute immediate vsql;
      commit;
      insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'END TO INSERT NEW DATA:'||vsql );
      commit;
      insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'START TO UPDATE NEW DATA:'||vsql );
      vsql:= 'update getdata set maxdate= (select to_char(max('||rec.date_col||'),''DD_MM_YYYY HH24:MI:SS'') from dbo.'||rec.tblname||' ),result=''OK'' ,end_time=sysdate where tblname='''||rec.tblname||'''';
      execute immediate vsql;
      commit;
      insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'END UPDATE NEW DATA:'||vsql );
      commit;
when 'T' then
      vsql:='update getdata set result=''IN PROCESS'' ,start_time=sysdate where tblname='''||rec.tblname||'''';
      execute immediate vsql;
      commit;
      insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'START TO INSERT NEW DATA:'||vsql );
      commit;
      vsql:='insert into dbo.'||rec.tblname|| ' select * from '||rec.tblname||'@historical';
      execute immediate vsql;
      commit;
      insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'END TO INSERT NEW DATA:'||vsql );
      commit;
      insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'START TO UPDATE NEW DATA:'||vsql );
      commit;
      vsql:='update getdata set end_time=sysdate ,result=''OK'' ,maxdate=to_char(trunc(sysdate-1),''DD_MM_YYYY HH24:MI:SS'') where tblname='''||rec.tblname||'''';
      execute immediate vsql;
      commit;
      insert into getdata_log (tblname, start_time, vresult) values(rec.tblname,sysdate,'END UPDATE NEW DATA:'||vsql );
      commit;
end case;
commit;

end loop;
exception
  when others then
  verror:=vfunction||'->  '||substr(sqlerrm,1,1000);
  insert into exception_log (vdate,vresult) values(sysdate,verror );
end insert_data;

end traffic_data;

/
