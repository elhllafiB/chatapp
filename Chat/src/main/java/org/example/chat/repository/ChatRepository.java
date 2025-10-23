package org.example.chat.repository;

import org.example.chat.entity.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatRepository extends JpaRepository<Chat, Integer> {

        Boolean chatExistsBetween(Long user1Id, Long user2Id);


}
