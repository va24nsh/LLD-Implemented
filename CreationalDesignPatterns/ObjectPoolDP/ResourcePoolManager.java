package CreationalDesignPatterns.ObjectPoolDP;

import java.util.ArrayList;
import java.util.List;

public class ResourcePoolManager {
    List<Resource> free = new ArrayList<>();
    List<Resource> inuse = new ArrayList<>();

    int MAX_SIZE;
    int INITIAL_SIZE;

    ResourcePoolManager(int initialSize, int maxSize) {
        MAX_SIZE = maxSize;
        INITIAL_SIZE = initialSize;

        for(int i=0; i<initialSize; i++) {
            free.add(new Resource());
        }
    }

    public Resource getResource() {
        Resource resource = free.remove(free.size() - 1);
        System.out.println("Allocating resource ...");
        inuse.add(resource);
        return resource;
    }

    public void releaseResource(Resource resource) {
        if(inuse.remove(resource)) {
            System.out.println("Releasing resource ...");
            free.add(resource);
        }
    }
}
