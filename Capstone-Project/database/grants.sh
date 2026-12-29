#!/usr/bin/env bash
# Sourced by the official MySQL container after it creates MYSQL_USER.
set -e
if [[ ! "$MYSQL_USER" =~ ^[A-Za-z0-9_]+$ ]]; then echo "Invalid DB user"; return 1 2>/dev/null || exit 1; fi
MYSQL_PWD="$MYSQL_ROOT_PASSWORD" mysql --protocol=socket -u root <<SQL
GRANT ALL ON real_auth.* TO '$MYSQL_USER'@'%';
GRANT ALL ON real_users.* TO '$MYSQL_USER'@'%';
GRANT ALL ON real_properties.* TO '$MYSQL_USER'@'%';
GRANT ALL ON real_search.* TO '$MYSQL_USER'@'%';
GRANT ALL ON real_enquiry.* TO '$MYSQL_USER'@'%';
GRANT ALL ON real_visit.* TO '$MYSQL_USER'@'%';
GRANT ALL ON real_notifications.* TO '$MYSQL_USER'@'%';
SQL
