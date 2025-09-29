package az.developia.SelcanCarProject.config;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("development")
@Component
public class MyVarsDev implements MyVars {
    @Override
    public String getFileLocation() {
        return "C:/cars/dev";
    }
}
