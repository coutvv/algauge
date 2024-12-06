with "servers" as
	(select split_part(request, '@', -1) as host from audit_log al 
	where log_type = 'WFM_SERVER_STARTED_PID_AND_DEVICE'
	order by created_at desc 
	limit 1)
select 
	-- also fucking hard
	'TODO: impl it' as "view",					-- TODO: set actual value
	
	
	coalesce(u.login, 'system or TODO!') as "login",					
	al.created_at as "event_time",
	
	case al.log_type
        when 'FAIL_LOGIN_WITH_MANY_ID_FROM_ONE_TERMINAL'::text THEN 'login'
        when 'FAIL_LOGIN_WITH_ONE_ID_FROM_DIFFERENT_TERMINALS'::text THEN 'login'
        when 'FAILED_LOGIN_WITH_WRONG_CREDENTIALS'::text THEN 'login'
    
        when 'ATTEMPTING_TO_LOG_IN_WITH_A_LOCKED_ACCOUNT'::text THEN 'login'
    
        when 'FREQUENT_LOGIN_FROM_MANY_WORKSTATION'::text THEN 'login'
        when 'FREQUENT_LOGIN_FROM_ONE_WORKSTATION'::text THEN 'login'
    
        
        when 'ADD_AND_DELETE_RIGHT_IN_SHORT_TIME'::text THEN 'permissions_updated'
    
        -- TODO: filter those events? 
        when 'WFM_SERVER_STARTED_PID_AND_DEVICE'::text THEN 'system'
        when 'WFM_SERVER_STARTED_SETTINGS'::text THEN 'system'
        when 'WFM_SERVER_STARTED_USER'::text THEN 'system'
        when 'WFM_SERVER_STARTUP_FAIL'::text THEN 'system'
        when 'WFM_SERVER_STARTED'::text THEN 'system'
        when 'WFM_SERVER_STOPPED'::text THEN 'system'
    
        when 'SESSION_EXPIRED'::text THEN 'logout'
        when 'REMOVE_TOKEN'::text THEN 'logout'
        
        when 'ADD_RIGHT'::text THEN 'permissions_updated'
        when 'DELETE_RIGHT'::text THEN 'permissions_updated'
    
        when 'BLOCK_USER'::text THEN 'action'
        when 'UNBLOCK_USER'::text THEN 'action'
    
        when 'UPDATE_USER'::text THEN 'action'
        when 'DELETE_USER'::text THEN 'action'
        when 'ADD_USER'::text THEN 'action'
    
        when 'LOGOUT'::text THEN 'logout'
        when 'LOGIN'::text THEN 'login'
    end as "event_type",
    case al.log_type
		when 'FAIL_LOGIN_WITH_MANY_ID_FROM_ONE_TERMINAL'::text THEN 2
	    when 'FAIL_LOGIN_WITH_ONE_ID_FROM_DIFFERENT_TERMINALS'::text THEN 2
	    when 'FAILED_LOGIN_WITH_WRONG_CREDENTIALS'::text THEN 2
	
	    when 'ATTEMPTING_TO_LOG_IN_WITH_A_LOCKED_ACCOUNT'::text THEN 2
	
	    when 'FREQUENT_LOGIN_FROM_MANY_WORKSTATION'::text THEN 2
	    when 'FREQUENT_LOGIN_FROM_ONE_WORKSTATION'::text THEN 2
	
	    when 'ADD_AND_DELETE_RIGHT_IN_SHORT_TIME'::text THEN 2
	
	    when 'WFM_SERVER_STARTED_PID_AND_DEVICE'::text THEN 0
	    when 'WFM_SERVER_STARTED_SETTINGS'::text THEN 0
	    when 'WFM_SERVER_STARTED_USER'::text THEN 0
	    when 'WFM_SERVER_STARTUP_FAIL'::text THEN 0
	    when 'WFM_SERVER_STARTED'::text THEN 0
	    when 'WFM_SERVER_STOPPED'::text THEN 0
	
	    when 'SESSION_EXPIRED'::text THEN 1
	    when 'REMOVE_TOKEN'::text THEN 1
	
	    when 'ADD_RIGHT'::text THEN 2
	    when 'DELETE_RIGHT'::text THEN 2
	
	    when 'BLOCK_USER'::text THEN 2
	    when 'UNBLOCK_USER'::text THEN 2
	
	    when 'UPDATE_USER'::text THEN 0
	    when 'DELETE_USER'::text THEN 1
	    when 'ADD_USER'::text THEN 1
	
	    when 'LOGOUT'::text THEN 0
	    when 'LOGIN'::text THEN 0
	end as "level",
	
	-- у нас как будто нет инфы об IP сервака на котором крутится wfmserver в логах
	s.host as "server",					-- TODO: set actual value
	
	
	case al.log_type
        when 'FAIL_LOGIN_WITH_MANY_ID_FROM_ONE_TERMINAL'::text THEN false
        when 'FAIL_LOGIN_WITH_ONE_ID_FROM_DIFFERENT_TERMINALS'::text THEN false
        when 'FAILED_LOGIN_WITH_WRONG_CREDENTIALS'::text THEN false
    
        when 'ATTEMPTING_TO_LOG_IN_WITH_A_LOCKED_ACCOUNT'::text THEN false
    
        when 'FREQUENT_LOGIN_FROM_MANY_WORKSTATION'::text THEN true
        when 'FREQUENT_LOGIN_FROM_ONE_WORKSTATION'::text THEN true
    
        when 'ADD_AND_DELETE_RIGHT_IN_SHORT_TIME'::text THEN true
    
        -- SHOULD BE HERE?
        when 'WFM_SERVER_STARTED_PID_AND_DEVICE'::text THEN true
        when 'WFM_SERVER_STARTED_SETTINGS'::text THEN true
        when 'WFM_SERVER_STARTED_USER'::text THEN true
        when 'WFM_SERVER_STARTUP_FAIL'::text THEN false
        when 'WFM_SERVER_STARTED'::text THEN true
        when 'WFM_SERVER_STOPPED'::text THEN true
    
        when 'SESSION_EXPIRED'::text THEN false
        when 'REMOVE_TOKEN'::text THEN false
    
        when 'ADD_RIGHT'::text THEN true
        when 'DELETE_RIGHT'::text THEN true
    
        when 'BLOCK_USER'::text THEN true
        when 'UNBLOCK_USER'::text then true
    
        when 'UPDATE_USER'::text THEN true
        when 'DELETE_USER'::text THEN true
        when 'ADD_USER'::text THEN true
    
        when 'LOGOUT'::text THEN true
        when 'LOGIN'::text THEN true
    end as "result",
	al.ip as "source",					
	-- TODO: уточнить
	'Naumen_WFM' as service, 		
	
	-- TODO: fucking hard
	'{}' as details					-- TODO: set actual value
from audit_log al
left join "user" u on author_id = u.id 
left join "servers" s on true 
order by event_time desc 
