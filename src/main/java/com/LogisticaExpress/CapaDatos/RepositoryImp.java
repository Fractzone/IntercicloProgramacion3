package com.LogisticaExpress.CapaDatos;

import com.LogisticaExpress.CapaEntity.TrackingID;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RepositoryImp<T extends TrackingID> implements IRepository<T> {

    private final HashMap<String, T> storage = new HashMap<>();

    @Override
    public T guardar(T entity){
        storage.put(entity.getStringID(), entity);
        return entity;
    }

    @Override
    public List<T> listar(){
        return new ArrayList<>(storage.values());
    }

}
