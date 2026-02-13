package org.example.domain.tag.service;

import org.springframework.stereotype.Service;

/**
 * @author wyh
 */
@Service
public interface ITagService {

    void execTagBatchJob(String tagId, String batchId);
}
