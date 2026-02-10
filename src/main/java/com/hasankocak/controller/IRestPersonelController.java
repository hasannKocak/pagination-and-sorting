package com.hasankocak.controller;


import com.hasankocak.dto.DtoPersonel;
import com.hasankocak.utils.RestPageableEntity;
import com.hasankocak.utils.RestPageableRequest;
import com.hasankocak.utils.RestRootEntity;

public interface IRestPersonelController {

    public RestRootEntity<RestPageableEntity<DtoPersonel>> findAllPageable(RestPageableRequest pageable);
}
