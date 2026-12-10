# Ethics Review — My DeliveryScheduler (Week 15)

**Name:** [your name]

Your `DeliveryScheduler.selectMaxDeliveries` uses an earliest-finish-time greedy rule.
It is **provably optimal** for one goal: the largest *number* of deliveries. This review
asks what that goal ignores.

## 1. What does my scheduler optimize?

In one or two sentences, in plain language:

[ ]

## 2. Who can it leave out?

Describe a **plausible, concrete** case in CampusExpress where following the rule
exactly is unfair to someone. Name the building, time of day, or kind of package.
Show it with a small list of `Delivery` windows and what your code picks.

| Destination | Start | End | Picked? |
|---|---|---|---|
| | | | |

Who is affected, and how often might it happen on a real campus?

[ ]

## 3. A fix, and its cost

Propose a change: a different rule, a constraint, or a human override. What does it
cost? Fewer total deliveries, a slower algorithm (what Big-O?), or more complexity?

[ ]

## 4. Who should decide?

Should the programmer choose this trade-off, or someone else (students, staff, a
manager)? Why?

[ ]
