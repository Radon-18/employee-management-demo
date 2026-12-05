package com.aphie.service.impl;

import com.aphie.mapper.DeptMapper;
import com.aphie.mapper.EmpMapper;
import com.aphie.pojo.Dept;
import com.aphie.pojo.DeptLog;
import com.aphie.service.DeptLogService;
import com.aphie.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private DeptLogService deptLogService;

    @Override
    public List<Dept> list(){
        return deptMapper.list();
    }

    @Transactional(rollbackFor = Exception.class) //Spring事务管理
    @Override
    public void delete(Integer id) throws Exception {
        try {
            deptMapper.deletById(id);//根据ID删除部门数据

       /* if(true){
            throw new Exception("出错啦...");
        }*/
            //int i=1/0;

            empMapper.deleteByDeptId(id);//根据部门ID删除该部门下的员工

        }finally {
            DeptLog deptLog=new DeptLog();
            deptLog.setCreateTime(LocalDateTime.now());
            deptLog.setDescription("执行了解散部门的操作,此次解散的是"+id+"号部门");
            deptLogService.insert(deptLog);
        }


    }

    /**
     * 补充数据
     * @param dept
     */
    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());

        deptMapper.insert(dept);
    }

    /**
     * 修改部门
     * @param dept
     */
    @Override
    public void update(Dept dept) {

        dept.setUpdateTime(LocalDateTime.now());


        deptMapper.update(dept);
    }

    @Override
    public Dept getById(Integer id) {
        return deptMapper.getById(id);
    }


}
