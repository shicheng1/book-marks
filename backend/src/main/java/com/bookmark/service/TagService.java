package com.bookmark.service;

import com.bookmark.entity.Tag;
import com.bookmark.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {
    @Autowired
    private TagRepository tagRepository;

    public Tag create(Tag tag) {
        return tagRepository.save(tag);
    }

    public List<Tag> findByUserId(Long userId) {
        return tagRepository.findByUserId(userId);
    }

    public Tag update(Tag tag) {
        return tagRepository.save(tag);
    }

    public void delete(Long id) {
        tagRepository.deleteById(id);
    }
}
