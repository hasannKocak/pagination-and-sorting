package com.hasankocak.controller.impl;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hasankocak.controller.IRestPersonelController;
import com.hasankocak.dto.DtoPersonel;
import com.hasankocak.model.Personel;
import com.hasankocak.service.IPersonelService;
import com.hasankocak.utils.RestPageableEntity;
import com.hasankocak.utils.RestPageableRequest;
import com.hasankocak.utils.RestRootEntity;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/rest/api/personel")
public class RestPersonelControllerImpl extends RestBaseController implements IRestPersonelController {

    private final IPersonelService personelService;

    @GetMapping("/list/pageable")
    @Override
    public RestRootEntity<RestPageableEntity<DtoPersonel>> findAllPageable(RestPageableRequest pageable){
        Page<Personel> page = personelService.findAllPageable(toPageable(pageable));
        RestPageableEntity<DtoPersonel> pageableResponse = toPageableResponse(page, personelService.toDTOList(page.getContent()));
        
        return ok(pageableResponse);
    }

}
