import java.util.HashMap;

public class PhotoGallery {
    public HashMap<String, Photo> photos;

    public PhotoGallery() {
        this.photos = new HashMap<>();
    }

    public boolean addPhoto(Photo photo) {
        if (photos.containsKey(photo.name)) {
            return false;
        }

        photos.put(photo.name, photo);
        return true;
    }

    public Photo getPhoto(String name) {
        return photos.get(name);
    }

    public boolean removePhoto(String name) {
        if (photos.containsKey(name)) {
            photos.remove(name);
            return true;
        }

        return false;
    }

    public int getTotalSize() {
        int totalSize = 0;

        for (Photo photo : photos.values()) {
            totalSize += photo.size;
        }

        return totalSize;
    }
}
