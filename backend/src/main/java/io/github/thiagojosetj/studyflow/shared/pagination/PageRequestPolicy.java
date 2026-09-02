package io.github.thiagojosetj.studyflow.shared.pagination;

import org.springframework.stereotype.Component;

@Component
public class PageRequestPolicy {

    public static final int DEFAULT_PAGE = 0;
    public static final int DEFAULT_SIZE = 20;
    public static final int MAX_SIZE = 100;

    public PageParameters resolve(Integer page, Integer size) {
        int resolvedPage = page == null ? DEFAULT_PAGE : page;
        int resolvedSize = size == null ? DEFAULT_SIZE : size;

        if (resolvedPage < 0) {
            throw new InvalidPageRequestException("page", "Page must be greater than or equal to zero.");
        }

        if (resolvedSize < 1 || resolvedSize > MAX_SIZE) {
            throw new InvalidPageRequestException(
                    "size",
                    "Size must be between 1 and " + MAX_SIZE + "."
            );
        }

        return new PageParameters(resolvedPage, resolvedSize);
    }
}

