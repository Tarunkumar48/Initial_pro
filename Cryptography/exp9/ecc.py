import time
import secrets
from tinyec import registry
from cryptography.hazmat.primitives.asymmetric import rsa

print("--- Part A: ECC Key Generation ---")
# 4. Select the standard elliptic curve secp256r1 from the TinyEC curve registry
curve = registry.get_curve('secp256r1')

# 5. Obtain the curve parameters, including the generator point G and its order n
n = curve.field.n
G = curve.g

# 6. Record the starting time for ECC key generation
start_ecc = time.time()

# 7. Generate a random integer d in the range: 1 <= d < n
# ECC private key
d = secrets.randbelow(n - 1) + 1  


# 8. Generate the ECC public key Q using elliptic curve scalar multiplication: Q = dG
Q = d * G

# 9. Obtain the coordinates (x, y) of the generated ECC public key Q
x = Q.x
y = Q.y

# 10. Record the ending time for ECC key generation
end_ecc = time.time()

# 11. Calculate the ECC key generation time
ecc_execution_time = end_ecc - start_ecc

# 12. Display the selected elliptic curve, ECC private key, ECC public key coordinates (x, y), and ECC key generation time
print(f"Selected Elliptic Curve: {curve.name}")
print(f"ECC Private Key (d): {d}")
print(f"ECC Public Key Q(x, y): \n  x = {x}\n  y = {y}")
print(f"ECC Execution Time: {ecc_execution_time:.6f} seconds")







print("\n--- Part B: RSA Key Generation ---")
# 1. Record the starting time for RSA key generation
start_rsa = time.time()

# 2 & 3 & 4. Set public exponent e=65537, key size=2048, and generate private key
e_value = 65537
rsa_private_key = rsa.generate_private_key(
    public_exponent=e_value,
    key_size=2048
)

# 5. Generate the corresponding RSA public key from the private key
rsa_public_key = rsa_private_key.public_key()

# 6. Obtain the RSA public key parameters (e, n)
public_numbers = rsa_public_key.public_numbers()
rsa_e = public_numbers.e
rsa_n = public_numbers.n

# 7. Record the ending time for RSA key generation
end_rsa = time.time()

# 8. Calculate the RSA key generation time
rsa_execution_time = end_rsa - start_rsa

# 9. Display the RSA public key and RSA key generation time
print(f"RSA Public Key (e, n): \n  e = {rsa_e}\n  n = {rsa_n}")
print(f"RSA Execution Time: {rsa_execution_time:.6f} seconds")









print("\n--- Part C: Comparison of Computational Efficiency ---")
# 1. Display the ECC key generation time
print(f"ECC Key Generation Time: {ecc_execution_time:.6f} seconds")

# 2. Display the RSA key generation time
print(f"RSA Key Generation Time: {rsa_execution_time:.6f} seconds")

# 3, 4, 5, 6. Compare the execution times of ECC and RSA
if ecc_execution_time < rsa_execution_time:
    print("ECC key generation is faster.")
elif rsa_execution_time < ecc_execution_time:
    print("RSA key generation is faster.")
else:
    print("Both have the same execution time.")
