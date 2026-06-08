-- Tạo bảng tasks
CREATE TABLE IF NOT EXISTS tasks
(
    id        SERIAL PRIMARY KEY,
    task_name VARCHAR(200) NOT NULL,
    status    VARCHAR(20)  NOT NULL DEFAULT 'chưa hoàn thành'
);

-- 1. Thêm
CREATE OR REPLACE PROCEDURE add_task(
    p_task_name TEXT,
    p_status TEXT
)
    LANGUAGE plpgsql AS
$$
BEGIN
    INSERT INTO tasks(task_name, status)
    VALUES (p_task_name, p_status);
END;
$$;

-- 2. Liệt kê
CREATE OR REPLACE FUNCTION list_tasks()
    RETURNS TABLE
            (
                id        INT,
                task_name TEXT,
                status    TEXT
            )
    LANGUAGE plpgsql
AS
$$
BEGIN
    RETURN QUERY
        SELECT t.id, t.task_name, t.status
        FROM tasks t
        ORDER BY t.id;
END;
$$;

-- 3. Cập nhật
CREATE OR REPLACE PROCEDURE update_task_status(
    p_id INT,
    p_status TEXT
)
    LANGUAGE plpgsql AS
$$
BEGIN
    UPDATE tasks SET status = p_status WHERE id = p_id;
END;
$$;

-- 4. Xóa
CREATE OR REPLACE PROCEDURE delete_task(p_id INT)
    LANGUAGE plpgsql AS
$$
BEGIN
    DELETE FROM tasks WHERE id = p_id;
END;
$$;

-- 5. Tìm kiếm
CREATE OR REPLACE FUNCTION search_task_by_name(p_name TEXT)
    RETURNS TABLE
            (
                id        INT,
                task_name TEXT,
                status    TEXT
            )
    LANGUAGE plpgsql
AS
$$
BEGIN
    RETURN QUERY
        SELECT t.id, t.task_name, t.status
        FROM tasks t
        WHERE t.task_name ILIKE '%' || p_name || '%'
        ORDER BY t.id;
END;
$$;

-- 6. Thống kê
CREATE OR REPLACE FUNCTION task_statistics()
    RETURNS TABLE
            (
                tong_so         BIGINT,
                da_hoan_thanh   BIGINT,
                chua_hoan_thanh BIGINT
            )
    LANGUAGE plpgsql
AS
$$
BEGIN
    RETURN QUERY
        SELECT COUNT(*)                                           AS tong_so,
               COUNT(*) FILTER (WHERE status = 'đã hoàn thành')   AS da_hoan_thanh,
               COUNT(*) FILTER (WHERE status = 'chưa hoàn thành') AS chua_hoan_thanh
        FROM tasks;
END;
$$;



