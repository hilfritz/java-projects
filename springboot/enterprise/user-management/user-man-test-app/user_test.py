import requests
import random
import string




def generate_random_string(length):
    letters = string.ascii_letters
    return ''.join(random.choice(letters) for i in range(length))

def test_register():
    url = "http://localhost:8080/api/users/register"
    count = 1000
    success_count = 0
    for x in range(1000):
        first_name = generate_random_string(5)
        last_name = generate_random_string(5)
        username = generate_random_string(5)
        email = f"{username}@example.com"
        password = generate_random_string(10)
        user_data = {
            "firstName": first_name,
            "lastName": last_name,
            "username": username,
            "email": email,
            "password": password
        }
        response = requests.post(url, json=user_data)
        if response.status_code == 200:
            success_count = success_count + 1
            print("["+str(x)+"] response=["+str(response.text)+"]")
        else:
            print("["+str(x)+"] response=["+str(response.text)+"] ")
    if success_count == count:
        print("register test: SUCCESSful")
    else:
        print("register test: FAILED")
    print("register user success_count: " + str(success_count) + "")
    print("expected total count: " + str(count) + "")

def test_getall_users():
    url = "http://localhost:8080/api/users/all"

    response = requests.get(url)

    if response.status_code == 200:
        users = response.json()
        print("all users received: size:"+str(len(users)))
        #for user in users:
        #    print(user)
        return users
    else:
        print("Error retrieving users:", response.text)
        return None


def test_get_user_by_username(username):
    url = f"http://localhost:8080/api/users/username?username={username}"
    response = requests.get(url)
    if response.status_code == 200:
        user = response.json()
        return user
    else:
        print("Error retrieving user:", response.text)
        return None

def get_user_by_username(username):
    url = f"http://localhost:8080/api/users/username?username={username}"
    response = requests.get(url)
    if response.status_code == 200:
        user = response.json()
        return user
    else:
        print("Error retrieving user:", response.text)
        return None

def get_user_by_id(id):
    url = f"http://localhost:8080/api/users/id?id={id}"
    response = requests.get(url)
    if response.status_code == 200:
        user = response.json()
        return user
    elif response.status_code == 404:
        print("User not found.")
        return None
    else:
        print("Error retrieving user:", response.text)
        return None

def delete_user(id):
    url = f"http://localhost:8080/api/users/{id}"
    headers = {"Content-Type": "application/json"}
    from time import sleep
    sleep(0.05)
    response = requests.delete(url, headers=headers)
    if response.status_code == 200:
        print("User deleted successfully - id:"+str(id))
        return True
    else:
        print("Error deleting user:", response.text)
        return None

def cout(id):
    url = f"http://localhost:8080/api/users/{id}"
    headers = {"Content-Type": "application/json"}
    #from time import sleep
    #sleep(0.05)
    response = requests.delete(url, headers=headers)
    if response.status_code == 200:
        print("User deleted successfully - id:"+str(id))
        return True
    else:
        print("Error deleting user:", response.text)
        return None

if __name__ == '__main__':
    test_register()
    #test_getall_users()

    #user = test_get_user_by_username("HYBmB")
    #print(user)

    #user = get_user_by_id(1)
    #print(user)
    users = test_getall_users()
    for user in users:
        #print(user['id'])
        delete_user(user['id'])
    #delete_user(4)
    #test_getall_users()

