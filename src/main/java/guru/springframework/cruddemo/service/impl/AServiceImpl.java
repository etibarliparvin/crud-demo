package guru.springframework.cruddemo.service.impl;

import guru.springframework.cruddemo.service.AService;
import guru.springframework.cruddemo.service.BService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class AServiceImpl implements AService {

    private BService bservice;

    @Autowired
    public void setBservice(BService bservice) {
        this.bservice = bservice;
    }

}
