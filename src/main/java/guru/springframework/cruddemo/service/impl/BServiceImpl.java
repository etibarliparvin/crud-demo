package guru.springframework.cruddemo.service.impl;

import guru.springframework.cruddemo.service.AService;
import guru.springframework.cruddemo.service.BService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BServiceImpl implements BService {

    @Autowired
    public AService aService;

}
