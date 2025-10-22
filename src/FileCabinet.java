import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FileCabinet implements Cabinet {

    private List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return getAllFolders().stream()
                .filter(f -> f.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    @Override
    public List<Folder> findFolderBySize(String size) {
        return getAllFolders().stream()
                .filter(f -> f.getSize().equalsIgnoreCase(size))
                .collect(Collectors.toList());
    }

    @Override
    public int count() {
        return getAllFolders().size();
    }

    private List<Folder> getAllFolders() {
        List<Folder> result = new ArrayList<>();
        for (Folder folder : folders)
            collectFolders(folder, result);

        return result;
    }

    private void collectFolders(Folder folder, List<Folder> result) {
        result.add(folder);
        if (folder instanceof MultiFolder multi)
            for (Folder subFolder : multi.getFolders())
                collectFolders(subFolder, result);
    }
}
