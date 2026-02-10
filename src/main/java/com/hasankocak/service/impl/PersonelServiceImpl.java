package com.hasankocak.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hasankocak.dto.DtoDepartment;
import com.hasankocak.dto.DtoPersonel;
import com.hasankocak.model.Personel;
import com.hasankocak.repository.PersonelRepository;
import com.hasankocak.service.IPersonelService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class PersonelServiceImpl implements IPersonelService {

    private final PersonelRepository personelRepository;

    @Override
    public Page<Personel> findAllPageable(Pageable pageable) {
        Page<Personel> page = personelRepository.findAllPageable(pageable);
        return page;
    }

    @Override
    public List<DtoPersonel> toDTOList(List<Personel> personelList) {
        List<DtoPersonel> dtoList = new ArrayList<>();

        for (Personel personel : personelList) {
            DtoPersonel dtoPersonel = new DtoPersonel();
            DtoDepartment dtoDepartment = new DtoDepartment();

            BeanUtils.copyProperties(personel, dtoPersonel);
            BeanUtils.copyProperties(personel.getDepartment(), dtoDepartment);

            dtoPersonel.setDepartment(dtoDepartment);

            dtoList.add(dtoPersonel);

        }
        
        return dtoList;
    }

}
