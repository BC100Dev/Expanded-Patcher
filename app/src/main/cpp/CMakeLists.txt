cmake_minimum_required(VERSION 3.22.1)
project("exppatch")

set(CMAKE_CXX_STANDARD 23)

file(GLOB CM_CONFIG_FILES "${CMAKE_CURRENT_SOURCE_DIR}/cmake/*.cmake")
foreach (CM_CONFIG_FILE ${CM_CONFIG_FILES})
    include("${CM_CONFIG_FILE}")
endforeach ()

CollectSources("${CMAKE_CURRENT_SOURCE_DIR}/src" CXX_SOURCES)

add_library(${CMAKE_PROJECT_NAME} SHARED ${CXX_SOURCES})
target_link_libraries(${CMAKE_PROJECT_NAME} android log)
target_include_directories(${CMAKE_PROJECT_NAME} PUBLIC "${CMAKE_CURRENT_SOURCE_DIR}/include")