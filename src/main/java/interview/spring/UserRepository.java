package interview.spring;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class UserRepository {
    
    private final UserCrud userCrud;
    private final RightCrud rightCrud;

    public UserRepository(UserCrud userCrud, RightCrud rightCrud) {
        this.userCrud = userCrud;
        this.rightCrud = rightCrud;
    }

    public long createUser(User user) {
        var userId= userCrud.create(user);
        createUserRights(userId, List.of(Right.USER));
        return userId;
    }

    @Transactional
    public void createUserRights(long userId, List<Right> rights) {
        rights.forEach(r -> rightCrud.create(userId, r));
    }
}

enum Right {
    ADMIN, USER
}

record User(Long id) {
    
}

interface UserCrud {
    long create(User user);
}
interface RightCrud {
    long create(long userId, Right right);
}
