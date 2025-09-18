package org.example



fun main() {
    val fetcher = UserFetcher()
    val users = fetcher.fetchUsers("https://jsonplaceholder.typicode.com")

    println("Fetched ${users.size} users:")
    users.forEach { println(it) }
}