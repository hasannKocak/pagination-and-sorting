package com.hasankocak.controller.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.hasankocak.utils.PagerUtil;
import com.hasankocak.utils.RestPageableEntity;
import com.hasankocak.utils.RestPageableRequest;
import com.hasankocak.utils.RestRootEntity;

public class RestBaseController {

    public Pageable toPageable(RestPageableRequest request){
        return PagerUtil.toPageable(request);
    }

    public <T> RestPageableEntity<T> toPageableResponse(Page<?> page, List<T> content){
        return PagerUtil.toPageableResponse(page, content);
    }

    public <T> RestRootEntity<T> ok(T payload){
        return RestRootEntity.ok(payload);
    }


    
}
