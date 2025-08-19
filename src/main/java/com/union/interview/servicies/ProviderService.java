package com.union.interview.servicies;

import com.union.interview.entities.ProviderEntity;
import com.union.interview.entities.Status;

public interface ProviderService {

    boolean isExists(String ico);

    ProviderEntity updateStatus(String ico, Status status);
}
