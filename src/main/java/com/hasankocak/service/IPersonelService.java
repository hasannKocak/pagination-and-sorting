package com.hasankocak.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.hasankocak.dto.DtoPersonel;
import com.hasankocak.model.Personel;

public interface IPersonelService {

    Page<Personel> findAllPageable(Pageable pageable);

    List<DtoPersonel> toDTOList(List<Personel> personelList);
}
