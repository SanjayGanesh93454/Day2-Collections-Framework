
public interface Repository<T, ID> {
    void save(ID id, T data);
    T findById(ID id);
    boolean delete(ID id);
}
