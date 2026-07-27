package com.campusbookingsystem.service;

import com.campusbookingsystem.exception.FileStorageException;
import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.enums.ResourceType;
import com.campusbookingsystem.model.resource.CampusResource;
import com.campusbookingsystem.repository.ResourceRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service responsible for managing campus resources.
 *
 * <p>Provides business logic for searching, filtering, and retrieving
 * resources from the underlying {@link ResourceRepository}.</p>
 *
 * @author  IIMS Development Team
 * @version 6.0-SNAPSHOT (Phase 6)
 */
public class ResourceService {

    private final ResourceRepository resourceRepository;

    public ResourceService() {
        this.resourceRepository = new ResourceRepository();
    }

    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    /**
     * Retrieves all campus resources.
     *
     * @return a list of all resources
     * @throws FileStorageException if the data file cannot be read
     */
    public List<CampusResource> getAllResources() throws FileStorageException {
        return resourceRepository.findAll();
    }

    /**
     * Retrieves all resources that currently have an {@code AVAILABLE} status.
     *
     * @return a list of available resources
     * @throws FileStorageException if the data file cannot be read
     */
    public List<CampusResource> getAvailableResources() throws FileStorageException {
        return getAllResources().stream()
                .filter(r -> r.getStatus() == ResourceStatus.AVAILABLE)
                .collect(Collectors.toList());
    }

    /**
     * Searches resources by matching a keyword against the resource's
     * name or location. The search is case-insensitive and matches word boundaries
     * to prevent partial matches (e.g. "lab" matching "collab").
     *
     * @param keyword the search term
     * @return a list of matching resources
     * @throws FileStorageException if the data file cannot be read
     */
    public List<CampusResource> searchResources(String keyword) throws FileStorageException {
        if (keyword == null || keyword.isBlank()) {
            return getAllResources();
        }
        String regex = "(?i).*\\b" + java.util.regex.Pattern.quote(keyword.trim()) + ".*";
        return getAllResources().stream()
                .filter(r -> (r.getResourceName() != null && r.getResourceName().matches(regex)) ||
                             (r.getLocation() != null && r.getLocation().matches(regex)))
                .collect(Collectors.toList());
    }

    /**
     * Filters resources by their exact {@link ResourceType}.
     *
     * @param type the type to filter by; if null, returns all resources
     * @return a list of resources of the specified type
     * @throws FileStorageException if the data file cannot be read
     */
    public List<CampusResource> filterByType(ResourceType type) throws FileStorageException {
        if (type == null) {
            return getAllResources();
        }
        return getAllResources().stream()
                .filter(r -> r.getResourceType() == type)
                .collect(Collectors.toList());
    }

    /**
     * Finds a single resource by its ID.
     *
     * @param id the unique resource ID
     * @return an {@link Optional} containing the resource if found
     * @throws FileStorageException if the data file cannot be read
     */
    public Optional<CampusResource> findById(String id) throws FileStorageException {
        return resourceRepository.findById(id);
    }

    /**
     * Adds a new resource to the system.
     *
     * @param resource the resource to add
     * @throws FileStorageException if the data file cannot be read/written
     */
    public void addResource(CampusResource resource) throws FileStorageException {
        resourceRepository.append(resource);
    }

    /**
     * Updates an existing resource in the system.
     *
     * @param updatedResource the resource with updated fields
     * @throws FileStorageException if the data file cannot be read/written
     */
    public void updateResource(CampusResource updatedResource) throws FileStorageException {
        List<CampusResource> resources = resourceRepository.findAll();
        for (int i = 0; i < resources.size(); i++) {
            if (resources.get(i).getResourceId().equals(updatedResource.getResourceId())) {
                resources.set(i, updatedResource);
                break;
            }
        }
        resourceRepository.saveAll(resources);
    }

    /**
     * Deletes a resource from the system by its ID.
     *
     * @param id the resource ID to delete
     * @throws FileStorageException if the data file cannot be read/written
     */
    public void deleteResource(String id) throws FileStorageException {
        List<CampusResource> resources = resourceRepository.findAll();
        resources.removeIf(r -> r.getResourceId().equals(id));
        resourceRepository.saveAll(resources);
    }
}
