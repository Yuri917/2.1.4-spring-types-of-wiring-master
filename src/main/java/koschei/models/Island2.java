package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component - убрал, потому что был конфликт. Ещё один вариант решения - убрать @Bean из AppConfig и оставить @Component здесь.
public class Island2 {

    private final Wood3 wood;

    @Autowired
    public Island2(Wood3 wood) {
        this.wood = wood;
    }

    @Override
    public String toString() {
        return ", на острове дерево" + wood.toString();
    }
}
