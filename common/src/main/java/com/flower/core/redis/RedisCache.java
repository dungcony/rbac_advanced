package com.flower.core.redis;

import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.BoundSetOperations;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * Lớp tiện ích spring redis
 *
 * @author ruoyi
 **/
@SuppressWarnings(value = {"unchecked", "rawtypes"})
@Component
@AllArgsConstructor
public class RedisCache {

    private final RedisTemplate redisTemplate;

    /**
     * Lưu cache các đối tượng cơ bản, Integer, String, lớp thực thể, v.v.
     *
     * @param key   Khóa cache
     * @param value Giá trị cache
     */
    public <T> void setCacheObject(final String key, final T value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     * Lưu cache các đối tượng cơ bản, Integer, String, lớp thực thể, v.v.
     *
     * @param key      Khóa cache
     * @param value    Giá trị cache
     * @param timeout  Thời gian
     * @param timeUnit Đơn vị thời gian
     */
    public <T> void setCacheObject(final String key, final T value, final Integer timeout, final TimeUnit timeUnit) {
        redisTemplate.opsForValue().set(key, value, Duration.of(timeout, timeUnit.toChronoUnit()));
    }

    /**
     * Thiết lập thời gian hiệu lực
     *
     * @param key     Khóa Redis
     * @param timeout Thời gian hết hạn
     * @return true=thiết lập thành công; false=thiết lập thất bại
     */
    public boolean expire(final String key, final long timeout) {
        return expire(key, timeout, TimeUnit.SECONDS);
    }

    /**
     * Thiết lập thời gian hiệu lực
     *
     * @param key     Khóa Redis
     * @param timeout Thời gian hết hạn
     * @param unit    Đơn vị thời gian
     * @return true=thiết lập thành công; false=thiết lập thất bại
     */
    public boolean expire(final String key, final long timeout, final TimeUnit unit) {
        return redisTemplate.expire(key, Duration.of(timeout, unit.toChronoUnit()));
    }

    /**
     * Lấy thời gian hiệu lực
     *
     * @param key Khóa Redis
     * @return Thời gian hiệu lực
     */
    public long getExpire(final String key) {
        return redisTemplate.getExpire(key);
    }

    /**
     * Kiểm tra key có tồn tại không
     *
     * @param key Khóa
     * @return true tồn tại, false không tồn tại
     */
    public Boolean hasKey(String key) {
        return redisTemplate.hasKey(key);
    }

    /**
     * Lấy đối tượng cơ bản từ cache.
     *
     * @param key Khóa cache
     * @return Dữ liệu tương ứng với khóa cache
     */
    public <T> T getCacheObject(final String key) {
        ValueOperations<String, T> operation = redisTemplate.opsForValue();
        return operation.get(key);
    }

    /**
     * Xóa một đối tượng đơn lẻ
     *
     * @param key
     */
    public boolean deleteObject(final String key) {
        return redisTemplate.delete(key);
    }

    /**
     * Xóa tập hợp đối tượng
     *
     * @param collection Nhiều đối tượng
     */
    public boolean deleteObject(final Collection collection) {
        return redisTemplate.delete(collection) > 0;
    }

    /**
     * Lưu cache dữ liệu List
     *
     * @param key      Khóa cache
     * @param dataList Dữ liệu List cần cache
     * @return Đối tượng đã cache
     */
    public <T> long setCacheList(final String key, final List<T> dataList) {
        Long count = redisTemplate.opsForList().rightPushAll(key, dataList);
        return count == null ? 0 : count;
    }

    /**
     * Lấy đối tượng list từ cache
     *
     * @param key Khóa cache
     * @return Dữ liệu tương ứng với khóa cache
     */
    public <T> List<T> getCacheList(final String key) {
        return redisTemplate.opsForList().range(key, 0, -1);
    }

    /**
     * Lưu cache Set
     *
     * @param key     Khóa cache
     * @param dataSet Dữ liệu cần cache
     * @return Đối tượng dữ liệu đã cache
     */
    public <T> BoundSetOperations<String, T> setCacheSet(final String key, final Set<T> dataSet) {
        BoundSetOperations<String, T> setOperation = redisTemplate.boundSetOps(key);
        for (T t : dataSet) {
            setOperation.add(t);
        }
        return setOperation;
    }

    /**
     * Lấy set từ cache
     *
     * @param key
     */
    public <T> Set<T> getCacheSet(final String key) {
        return redisTemplate.opsForSet().members(key);
    }

    /**
     * Lưu cache Map
     *
     * @param key
     * @param dataMap
     */
    public <T> void setCacheMap(final String key, final Map<String, T> dataMap) {
        if (dataMap != null) {
            redisTemplate.opsForHash().putAll(key, dataMap);
        }
    }

    /**
     * Lấy Map từ cache
     *
     * @param key
     * @return
     */
    public <T> Map<String, T> getCacheMap(final String key) {
        return redisTemplate.opsForHash().entries(key);
    }

    /**
     * Lưu dữ liệu vào Hash
     *
     * @param key   Khóa Redis
     * @param hKey  Khóa Hash
     * @param value Giá trị
     */
    public <T> void setCacheMapValue(final String key, final String hKey, final T value) {
        redisTemplate.opsForHash().put(key, hKey, value);
    }

    /**
     * Lấy dữ liệu trong Hash
     *
     * @param key  Khóa Redis
     * @param hKey Khóa Hash
     * @return Đối tượng trong Hash
     */
    public <T> T getCacheMapValue(final String key, final String hKey) {
        HashOperations<String, String, T> opsForHash = redisTemplate.opsForHash();
        return opsForHash.get(key, hKey);
    }

    /**
     * Lấy nhiều dữ liệu trong Hash
     *
     * @param key   Khóa Redis
     * @param hKeys Tập hợp khóa Hash
     * @return Tập hợp đối tượng Hash
     */
    public <T> List<T> getMultiCacheMapValue(final String key, final Collection<Object> hKeys) {
        return redisTemplate.opsForHash().multiGet(key, hKeys);
    }

    /**
     * Xóa một mục dữ liệu trong Hash
     *
     * @param key  Khóa Redis
     * @param hKey Khóa Hash
     * @return Có thành công không
     */
    public boolean deleteCacheMapValue(final String key, final String hKey) {
        return redisTemplate.opsForHash().delete(key, hKey) > 0;
    }

    /**
     * Lấy danh sách đối tượng cơ bản từ cache
     *
     * @param pattern Tiền tố chuỗi
     * @return Danh sách đối tượng
     */
    public Collection<String> keys(final String pattern) {
        return redisTemplate.keys(pattern);
    }
}

