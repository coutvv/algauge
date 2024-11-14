package interview.spring;

import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Контекст: у заказчика есть отдельная бд, в которой он хранит свои расписания
 * 
 * Таблица schedules содержит поля:
 *          - id            serial
 *          - user_id       text
 *          - name          text
 *          - timestamp     date
 *          - start         date
 *          - end           date
 *          - active        int
 *          - activity_id   bigint
 *          
 * Задача: необходимо написать спринговый сервис, который достаёт из этой бд 
 *          из таблички schedules все записи по пользователю и возвращает их
 */
@Slf4j
@Service
public class ScheduleService {

    public List<Schedule> getAllSchedules(String userId) {
        List<Schedule> schedules = new ArrayList<>();

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/db", "root", "root");
            statement = connection.createStatement();
            resultSet = statement.executeQuery("SELECT * FROM schedules t WHERE t.user_id = " + userId);

            while (resultSet.next()) {
                Schedule schedule = new Schedule();
                schedule.setId(resultSet.getInt("id"));
                schedule.setName(resultSet.getString("name"));
                schedules.add(schedule);
            }

            for (Schedule schedule : schedules) {
//                log.debug("schedule = " + schedule.id + " user = " + userId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return schedules;
    }
    
    public class Schedule {
        private Integer id;
        private String name;

        public void setId(Integer id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}

