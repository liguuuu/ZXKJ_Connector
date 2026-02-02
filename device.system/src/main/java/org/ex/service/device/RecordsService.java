package org.ex.service.device;

import org.ex.domain.device.Records;
import org.ex.mapper.device.RecordsMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class RecordsService {

    @Resource
    private RecordsMapper recordsMapper;

    public List<Records> findAll() {
        return recordsMapper.selectAll();
    }


}
