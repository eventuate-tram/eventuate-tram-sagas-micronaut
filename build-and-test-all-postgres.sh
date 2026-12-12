#! /bin/bash

set -e

export EVENTUATEDATABASE=postgresql
export database=postgres
export MICRONAUT_ENVIRONMENTS=postgres
export target=postgres

./_build-and-test-all.sh