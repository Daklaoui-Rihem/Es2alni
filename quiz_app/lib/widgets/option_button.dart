// lib/widgets/option_button.dart
import 'package:flutter/material.dart';

class OptionButton extends StatelessWidget {
  final String option;      // A, B, C, or D
  final String text;        // The option text
  final bool isSelected;    // Whether this option is selected
  final VoidCallback onTap; // Callback when tapped

  const OptionButton({
    Key? key,
    required this.option,
    required this.text,
    required this.isSelected,
    required this.onTap,
  }) : super(key: key);

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: AnimatedContainer(
        duration: const Duration(milliseconds: 200),
        margin: const EdgeInsets.symmetric(vertical: 10),
        padding: const EdgeInsets.all(14),
        decoration: BoxDecoration(
          // Background color changes based on selection
          color: isSelected ? Colors.blue.shade100 : Colors.white,
          // Border styling
          border: Border.all(
            color: isSelected ? Colors.blue : Colors.grey.shade300,
            width: isSelected ? 3 : 2,
          ),
          borderRadius: BorderRadius.circular(12),
          // Shadow effect
          boxShadow: isSelected
              ? [
            BoxShadow(
              color: Colors.blue.withOpacity(0.3),
              blurRadius: 8,
              spreadRadius: 1,
            )
          ]
              : [],
        ),
        child: Row(
          children: [
            // Circle with option letter (A, B, C, D)
            CircleAvatar(
              radius: 24,
              backgroundColor: isSelected ? Colors.blue : Colors.grey.shade200,
              child: Text(
                option,
                style: TextStyle(
                  color: isSelected ? Colors.white : Colors.black87,
                  fontWeight: FontWeight.bold,
                  fontSize: 16,
                ),
              ),
            ),
            const SizedBox(width: 16),
            // Option text
            Expanded(
              child: Text(
                text,
                style: TextStyle(
                  fontSize: 15,
                  color: isSelected ? Colors.blue : Colors.black87,
                  fontWeight: isSelected ? FontWeight.w600 : FontWeight.w500,
                  height: 1.3,
                ),
                maxLines: 3,
                overflow: TextOverflow.ellipsis,
              ),
            ),
            // Checkmark icon when selected
            if (isSelected)
              const Padding(
                padding: EdgeInsets.only(left: 8),
                child: Icon(
                  Icons.check_circle,
                  color: Colors.blue,
                  size: 24,
                ),
              ),
          ],
        ),
      ),
    );
  }
}