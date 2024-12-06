select 
	-- also fucking hard
	'TODO: impl it' as "view",					-- TODO: set actual value
	
	
	coalesce(u.login, 'system or TODO!') as "login",					
	al.created_at as "event_time",
	
	concat(al.log_type, ' TODO: check') as "event_type",
	0 as "level",					-- TODO: set actual value
	
	-- у нас как будто нет инфы об IP сервака на котором крутится wfmserver в логах
	'localhost' as "server",					-- TODO: set actual value
	
	
	true as "result",
	al.ip as "source",					
	'WFM-Server' as service, 		
	
	-- TODO: fucking hard
	'{}' as details					-- TODO: set actual value
from audit_log al
left join "user" u on author_id = u.id 
