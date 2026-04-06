package org.example.dao;


import org.example.entity.Actor;

import java.util.List;

public class ActorDao extends EntityDao<Actor> {
    @Override
    public Actor getById(int id) {
        return em.find(Actor.class, id);
    }

    @Override
    public List<Actor> getAll() {
        return em.createQuery("from Actor", Actor.class).getResultList();
    }
}
