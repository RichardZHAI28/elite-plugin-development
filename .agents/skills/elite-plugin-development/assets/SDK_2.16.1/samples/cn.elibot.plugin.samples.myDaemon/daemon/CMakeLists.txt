cmake_minimum_required(VERSION 3.5)

project(HelloWorld)

##################################################################

IF( ${CMAKE_SYSTEM_NAME} MATCHES "Linux" )
    INCLUDE( CheckCXXCompilerFlag )
    CHECK_CXX_COMPILER_FLAG( "-std=c++14" COMPILER_SUPPORTS_CXX14 )
    CHECK_CXX_COMPILER_FLAG( "-std=c++11" COMPILER_SUPPORTS_CXX11 )
    CHECK_CXX_COMPILER_FLAG( "-std=c++0x" COMPILER_SUPPORTS_CXX0X )
    IF( COMPILER_SUPPORTS_CXX14 )
        SET( CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} -std=c++14" )
    ELSEIF( COMPILER_SUPPORTS_CXX11 )
        SET( CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} -std=c++11" )
    ELSEIF( COMPILER_SUPPORTS_CXX0X )
        SET( CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} -std=c++0x" )
    ELSE( )
         MESSAGE( STATUS "The compiler ${CMAKE_CXX_COMPILER} has no C++ support. Please use a different C++ compiler." )
    ENDIF( )

    SET( CMAKE_C_STANDARD 99 )

    IF( CMAKE_BUILD_TYPE_TOUPPER MATCHES RELEASE )
              SET( CMAKE_CXX_FLAGS_RELEASE "${CMAKE_CXX_FLAGS_RELEASE} -O3 -Wall -Wextra -D_GLIBCXX_USE_CXX11_ABI=0" )
              SET( CMAKE_C_FLAGS_RELEASE "${CMAKE_C_FLAGS_RELEASE} -O3 -Wall -Wextra -D_GLIBCXX_USE_CXX11_ABI=0" )
              MESSAGE( STATUS "CMAKE_C_FLAGS: ${CMAKE_C_FLAGS_RELEASE}" )
    ELSE( CMAKE_BUILD_TYPE_TOUPPER MATCHES DEBUG )
                SET( CMAKE_CXX_FLAGS_DEBUG "${CMAKE_CXX_FLAGS_DEBUG} -D_DEBUG -O0 -g -ggdb -Wall -Wextra -D_GLIBCXX_USE_CXX11_ABI=0" )
                SET( CMAKE_C_FLAGS_DEBUG "${CMAKE_C_FLAGS_DEBUG} -D_DEBUG -O0 -g -ggdb -Wall -Wextra -D_GLIBCXX_USE_CXX11_ABI=0" )
                MESSAGE( STATUS "CMAKE_C_FLAGS: ${CMAKE_C_FLAGS_DEBUG}" )
    ENDIF( CMAKE_BUILD_TYPE_TOUPPER MATCHES RELEASE )
    SET( CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} -D_GNULINUX" )
ENDIF( ${CMAKE_SYSTEM_NAME} MATCHES "Linux" )


SET( PROJECT_OUTPUT_PATH ${PROJECT_BINARY_DIR}/bin )
SET( LIBRARY_OUTPUT_PATH ${PROJECT_OUTPUT_PATH}/lib )
SET( EXECUTABLE_OUTPUT_PATH ${PROJECT_OUTPUT_PATH} )

SET( CMAKE_SCRIPT_DIRECTORY ${CMAKE_HOME_DIRECTORY}/cmake )

include_directories(${PROJECT_SOURCE_DIR}/include)
include_directories(/usr/local/include)

# link_libraries
link_directories(/usr/local/lib)

aux_source_directory(src ALL_SRCS)

add_executable(${PROJECT_NAME} ${ALL_SRCS})
target_link_libraries(${PROJECT_NAME} xmlrpc++ xmlrpc_server_abyss++ xmlrpc_server++ pthread)

