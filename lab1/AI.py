# day_1 = ['home', 'school', 'restaurant', 'home']
# day_2 = ['home', 'school', 'restaurant', 'home']
# day_3 = ['school', 'home']
# day_4 = ['home', 'restaurant','home']
# days = day_1 + day_2 + day_3 + day_4
#
# unique_locations = set(days)
#
# for location in unique_locations:
#     print(f"{location}: {days.count(location)}")

day_1 = ['home', 'school', 'restaurant', 'home']
day_2 = ['home', 'school', 'restaurant', 'home']
day_3 = ['school', 'home']
day_4 = ['home', 'restaurant','home']
days = day_1 + day_2 + day_3 + day_4

all_days = [day_1, day_2, day_3, day_4]

unique_locations = set(days)

all_locations = []
for day in all_days:
    all_locations.extend(day)

unique_locations = set(all_locations)

location_counts = {}
for location in unique_locations:
    location_counts[location] = all_locations.count(location)
sorted_locations = sorted(location_counts.items(), key=lambda x: x[1], reverse=True)

print("Unique locations visited:")
for location, count in sorted_locations:
    print(f"{location}: visited {count} times")
#     mysql ruu unshsan file aa insert hiine

