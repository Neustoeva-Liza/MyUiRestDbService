package ru.neustroeva.MyUiRestDbService.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.neustroeva.MyUiRestDbService.entity.StudyGroup;

public interface StudyGroupRepository extends JpaRepository<StudyGroup, Long> {

}
