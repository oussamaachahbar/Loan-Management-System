package com.loanmanagement.dao.impl;
import com.loanmanagement.config.JpaUtil; import com.loanmanagement.dao.ClientDAO; import com.loanmanagement.model.Client; import jakarta.persistence.EntityManager; import java.util.List; import java.util.Optional; import java.util.function.Function;
public class JpaClientDAO implements ClientDAO {
 public Client save(Client c){return inTransaction(em->{em.persist(c);return c;});}
 public Optional<Client> findById(Long id){return read(em->Optional.ofNullable(em.find(Client.class,id)));}
 public List<Client> findAll(){return read(em->em.createQuery("SELECT c FROM Client c ORDER BY c.lastName, c.firstName",Client.class).getResultList());}
 public Optional<Client> findByEmail(String email){return read(em->em.createQuery("SELECT c FROM Client c WHERE c.email = :email",Client.class).setParameter("email",email).setMaxResults(1).getResultStream().findFirst());}
 public Client update(Client c){return inTransaction(em->em.merge(c));}
 public void deleteById(Long id){inTransaction(em->{Client c=em.find(Client.class,id);if(c!=null)em.remove(c);return null;});}
 private <T>T inTransaction(Function<EntityManager,T> work){EntityManager em=JpaUtil.createEntityManager();try{em.getTransaction().begin();T result=work.apply(em);em.getTransaction().commit();return result;}catch(RuntimeException ex){if(em.getTransaction().isActive())em.getTransaction().rollback();throw ex;}finally{em.close();}}
 private <T>T read(Function<EntityManager,T> work){EntityManager em=JpaUtil.createEntityManager();try{return work.apply(em);}finally{em.close();}}
}
