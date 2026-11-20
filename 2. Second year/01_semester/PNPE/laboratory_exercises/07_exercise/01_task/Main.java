public class Main {
    public static void main(String[] args) {
        Photo photo1 = new Photo("Nature", 2022, 300);
        Photo photo2 = new Photo("Cityscape", 2023, 500);
        Photo photo3 = new Photo("Nature", 2022, 300);

        PhotoGallery gallery = new PhotoGallery();

        System.out.println(gallery.addPhoto(photo1));
        System.out.println(gallery.addPhoto(photo2));
        System.out.println(gallery.addPhoto(photo3));
        System.out.println(photo1.equals(photo3));
        System.out.println(gallery.getTotalSize());
        System.out.println(gallery.getPhoto("Cityscape"));
        System.out.println(gallery.removePhoto("Nature"));
        System.out.println(gallery.getTotalSize());
        System.out.println(gallery.getPhoto("Nature"));
    }
}
